package jp.ruly.training.ooka.user_search.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.ruly.training.ooka.user_search.model.User;

@Mapper
public interface UserMapper {
	User findById(long id);
}