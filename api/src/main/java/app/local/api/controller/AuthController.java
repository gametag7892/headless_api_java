package app.local.api.controller;

import app.local.api.dto.LoginRequest;
import app.local.api.dto.TokenResponse;
import app.local.api.security.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/login")
public class AuthController {
	private final AuthenticationManager manager;
	private final TokenService tokenService;
	
	public AuthController(AuthenticationManager manager, TokenService tokenService) {
		this.manager = manager;
		this.tokenService = tokenService;
	}
	
	@PostMapping
	public ResponseEntity<TokenResponse> efetuarLogin(@RequestBody LoginRequest dados){
		var authToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
		var authentication = manager.authenticate(authToken);
		var tokenJWT = tokenService.gerarToken((UserDetails) authentication.getPrincipal());
		
		return ResponseEntity.ok(new TokenResponse(tokenJWT));
	}
}
