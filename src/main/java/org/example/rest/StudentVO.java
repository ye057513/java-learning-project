package org.example.rest;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Email;

/**
 * 入参校验对象：新增/更新学生时的请求体
 * TODO 清单：
 * 1. 字段：id(Integer)、name(String)、age(Integer)、email(String)、password(String)
 * 2. 校验注解：name@NotBlank、age@NotNull+@Min(1)+@Max(150)、email@Email、password@NotBlank
 * 3. 补所有 getter/setter
 */
public class StudentVO {
    private String role;
    // TODO: 在这里实现以上清单
    private Integer id;
    @NotBlank(message = "姓名不能为空")
    private String name;
    @NotNull(message = "年龄不能为空")
    @Min(value = 1, message = "年龄不能小于1")
    @Max(value = 150, message = "年龄不能大于150")
    private Integer age;
    @Email(message = "邮箱格式错误")
    private String email;
    @NotBlank(message = "密码不能为空")
    private String password;

    public void setId(Integer id){this.id = id;}
    public Integer getId(){return id;}
    public void setName(String name){this.name = name;}
    public String getName(){return name;}
    public void setAge(Integer age){this.age = age;}
    public Integer getAge(){return age;}
    public void setEmail(String email){this.email = email;}
    public String getEmail(){return email;}
    public void setPassword(String password){this.password = password;}
    public String getPassword(){return password;}
    public void setRole(String role){this.role = role;}
    public String getRole(){return role;}


}
