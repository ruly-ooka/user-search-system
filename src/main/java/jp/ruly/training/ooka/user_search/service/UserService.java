package jp.ruly.training.ooka.user_search.service;

import org.springframework.stereotype.Service;

import jp.ruly.training.ooka.user_search.mapper.UserMapper;
import jp.ruly.training.ooka.user_search.model.User;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	private final UserMapper userMapper;

	public User getById(long id) {
		return userMapper.findById(id);
	}
}