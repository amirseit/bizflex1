package com.bizflex1.api;

import com.bizflex1.shared.TenantContext;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
  @GetMapping("/health")
  public String health() { return "OK"; }

  @GetMapping("/whoami")
  public Object whoami(@AuthenticationPrincipal Jwt jwt) {
    return new Object() {
      public final String sub = jwt.getSubject();
      public final String username = jwt.getClaimAsString("preferred_username");
      public final String tenant = TenantContext.get();
      public final Object roles = jwt.getClaim("realm_access");
      public final Object aud = jwt.getAudience();
    };
  }
}
