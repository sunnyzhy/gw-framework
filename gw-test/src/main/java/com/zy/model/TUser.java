package com.zy.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.zy.constraints.Pattern;
import com.zy.crypto.EncryptField;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import javax.persistence.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Table(name = "`t_user`")
public class TUser {
    @Id
    @Column(name = "`id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "`name`")
    @Size(max = 255, message = "的长度不能超过255个字符")
    private String name;

    @Column(name = "`password`")
    @Size(max = 64, message = "的长度不能超过64个字符")
    private String password;

    @Column(name = "`addr`")
    @Size(max = 255, message = "的长度不能超过255个字符")
    private String addr;

    @Column(name = "`mobile_phone`")
    @Size(max = 64, message = "的长度不能超过64个字符")
    @Pattern(regexp = "1[3456789]\\d{9}", message = "格式不正确")
    @EncryptField
    private String mobilePhone;

    @Column(name = "`email`")
    @Size(max = 64, message = "的长度不能超过64个字符")
    @Email(message = "格式不正确")
    @EncryptField
    private String email;

    /**
     * @return id
     */
    public Integer getId() {
        return id;
    }

    /**
     * @param id
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return addr
     */
    public String getAddr() {
        return addr;
    }

    /**
     * @param addr
     */
    public void setAddr(String addr) {
        this.addr = addr;
    }

    /**
     * @return mobile_phone
     */
    public String getMobilePhone() {
        return mobilePhone;
    }

    /**
     * @param mobilePhone
     */
    public void setMobilePhone(String mobilePhone) {
        this.mobilePhone = mobilePhone;
    }

    /**
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * @param email
     */
    public void setEmail(String email) {
        this.email = email;
    }
}