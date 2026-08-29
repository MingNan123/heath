package com.itheima.dao;

import com.itheima.pojo.Member;

/**
 * 会员数据持久化层接口
 */
public interface MemberDao {
    public Member findByTelephone(String telephone);//根据手机号查询会员信息
    public void add(Member member);//新增会员
}
