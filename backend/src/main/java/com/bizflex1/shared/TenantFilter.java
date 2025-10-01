package com.bizflex1.shared;

import jakarta.servlet.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class TenantFilter implements Filter {
  @Override
  public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
      throws IOException, ServletException {
    try {
      var auth = SecurityContextHolder.getContext().getAuthentication();
      if (auth != null && auth.getPrincipal() instanceof Jwt jwt) {
        String tenant = jwt.getClaimAsString("tenant_id");
        if (tenant != null) TenantContext.set(tenant);
      }
      chain.doFilter(req, res);
    } finally {
      TenantContext.clear();
    }
  }
}
