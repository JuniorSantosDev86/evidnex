package br.com.evidnex.auth.service;

import br.com.evidnex.auth.dto.AuthResponse;
import br.com.evidnex.auth.dto.LoginRequest;
import br.com.evidnex.auth.dto.RegisterRequest;
import br.com.evidnex.auth.security.AuthenticatedUser;
import br.com.evidnex.auth.security.JwtService;
import br.com.evidnex.auth.security.JwtToken;
import br.com.evidnex.shared.exception.EmailAlreadyExistsException;
import br.com.evidnex.shared.exception.InvalidCredentialsException;
import br.com.evidnex.user.domain.User;
import br.com.evidnex.user.repository.UserRepository;
import br.com.evidnex.workspace.domain.Workspace;
import br.com.evidnex.workspace.domain.WorkspaceMember;
import br.com.evidnex.workspace.domain.WorkspaceMemberRole;
import br.com.evidnex.workspace.repository.WorkspaceMemberRepository;
import br.com.evidnex.workspace.repository.WorkspaceRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final WorkspaceMemberRepository workspaceMemberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthResponseMapper authResponseMapper;

    public AuthService(
            UserRepository userRepository,
            WorkspaceRepository workspaceRepository,
            WorkspaceMemberRepository workspaceMemberRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthResponseMapper authResponseMapper
    ) {
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
        this.workspaceMemberRepository = workspaceMemberRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authResponseMapper = authResponseMapper;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String email = normalizeEmail(request.email());
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException();
        }

        User user = userRepository.save(new User(
                request.name().trim(),
                email,
                passwordEncoder.encode(request.password())
        ));
        Workspace workspace = workspaceRepository.save(new Workspace("Workspace de " + user.getName(), user.getId()));
        workspaceMemberRepository.save(new WorkspaceMember(workspace.getId(), user.getId(), WorkspaceMemberRole.OWNER));

        return buildAuthResponse(user, workspace);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(normalizeEmail(request.email()))
                .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        Workspace workspace = findCurrentWorkspace(user);
        return buildAuthResponse(user, workspace);
    }

    private AuthResponse buildAuthResponse(User user, Workspace workspace) {
        JwtToken token = jwtService.generate(new AuthenticatedUser(
                user.getId(),
                workspace.getId(),
                user.getName(),
                user.getEmail()
        ));
        return authResponseMapper.toAuthResponse(user, workspace, token);
    }

    private Workspace findCurrentWorkspace(User user) {
        WorkspaceMember member = workspaceMemberRepository.findFirstByUserId(user.getId())
                .orElseThrow(InvalidCredentialsException::new);
        return workspaceRepository.findById(member.getWorkspaceId())
                .orElseThrow(InvalidCredentialsException::new);
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase();
    }
}
