package org.kilicmarble.erp.services.mapper;

import org.kilicmarble.erp.domain.user.User;
import org.kilicmarble.erp.dto.request.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class UserMapper {

    public List<UserDto> usersToUserDtos(List<User> users) {
        return users.stream().filter(Objects::nonNull).map(this::userToUserDto).toList();
    }

    public UserDto userToUserDto(User user) {
        return new UserDto(user);
    }
}
