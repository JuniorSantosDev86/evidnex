package br.com.evidnex.auth.service;

import br.com.evidnex.auth.dto.AuthResponse;
import br.com.evidnex.auth.dto.MeResponse;
import br.com.evidnex.auth.dto.UserSummaryResponse;
import br.com.evidnex.auth.dto.WorkspaceSummaryResponse;
import br.com.evidnex.auth.security.JwtToken;
import br.com.evidnex.user.domain.User;
import br.com.evidnex.workspace.domain.Workspace;
import org.springframework.stereotype.Component;

@Component
public class AuthResponseMapper {

    public AuthResponse toAuthResponse(User user, Workspace workspace, JwtToken token) {
        return new AuthResponse(
                token.value(),
                token.expiresAt(),
                toUserSummary(user),
                toWorkspaceSummary(workspace)
        );
    }

    public MeResponse toMeResponse(User user, Workspace workspace) {
        return new MeResponse(toUserSummary(user), toWorkspaceSummary(workspace));
    }

    private UserSummaryResponse toUserSummary(User user) {
        return new UserSummaryResponse(user.getId(), user.getName(), user.getEmail());
    }

    private WorkspaceSummaryResponse toWorkspaceSummary(Workspace workspace) {
        return new WorkspaceSummaryResponse(workspace.getId(), workspace.getName());
    }
}
