package br.com.evidnex.auth.service;

import br.com.evidnex.auth.dto.MeResponse;
import br.com.evidnex.auth.security.AuthenticatedUser;
import br.com.evidnex.shared.exception.AuthenticatedUserNotFoundException;
import br.com.evidnex.user.domain.User;
import br.com.evidnex.user.repository.UserRepository;
import br.com.evidnex.workspace.domain.Workspace;
import br.com.evidnex.workspace.repository.WorkspaceRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CurrentUserService {

    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;
    private final AuthResponseMapper authResponseMapper;

    public CurrentUserService(
            UserRepository userRepository,
            WorkspaceRepository workspaceRepository,
            AuthResponseMapper authResponseMapper
    ) {
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
        this.authResponseMapper = authResponseMapper;
    }

    @Transactional(readOnly = true)
    public MeResponse getMe() {
        AuthenticatedUser authenticatedUser = getAuthenticatedUser();
        User user = userRepository.findById(authenticatedUser.userId())
                .orElseThrow(AuthenticatedUserNotFoundException::new);
        Workspace workspace = workspaceRepository.findById(authenticatedUser.workspaceId())
                .orElseThrow(AuthenticatedUserNotFoundException::new);

        return authResponseMapper.toMeResponse(user, workspace);
    }

    private AuthenticatedUser getAuthenticatedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof AuthenticatedUser authenticatedUser)) {
            throw new AuthenticatedUserNotFoundException();
        }
        return authenticatedUser;
    }
}
