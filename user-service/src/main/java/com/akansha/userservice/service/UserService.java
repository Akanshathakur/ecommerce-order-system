package com.akansha.userservice.service;

import com.akansha.userservice.dto.RegisterRequest;
import com.akansha.userservice.dto.UserResponse;

public interface UserService {
	
	 UserResponse registerUser(RegisterRequest request);

}
