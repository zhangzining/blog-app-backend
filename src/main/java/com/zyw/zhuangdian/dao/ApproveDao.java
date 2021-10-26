package com.zyw.zhuangdian.dao;

import java.util.List;
import java.util.Map;

public interface ApproveDao {
    void addApprove(Map in);
    void updateApprove(Map in);
    void deleteApprove(Map in);
    List<Map> listApproves(Map in);
    int listApprovesCount(Map in);
}
