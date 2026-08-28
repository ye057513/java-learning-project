package org.example.mbp;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudentMapper extends BaseMapper<StudentEntity> {
    @Select("select * from student where name = #{name}")
    StudentEntity getByName(String name);

}
