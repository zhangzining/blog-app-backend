package com.zyw.zhuangdian.dao.impl;

import com.zyw.zhuangdian.dao.BaseDao;
import com.zyw.zhuangdian.dao.PaperDao;
import com.zyw.zhuangdian.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class PaperDaoImpl extends BaseDao implements PaperDao {
    @Override
    public void addPaper(Map in) {
        int i = sqlTemplate.insert("PaperDaoImpl.addPaper",in);
        if (i<1){
            throw new MyDaoException("插入试卷记录失败");
        }
    }

    @Override
    public void updatePaper(Map in) {
        int i = sqlTemplate.update("PaperDaoImpl.updatePaper",in);
        if (i<1){
            throw new MyDaoException("更新试卷记录失败");
        }
    }

    @Override
    public List<Map> listPaper(Map in) {
        List<Map> list = sqlTemplate.selectList("PaperDaoImpl.listPapers",in);
        return list;
    }

    @Override
    public int listPapersCount(Map in) {
        List<Map> list = sqlTemplate.selectList("PaperDaoImpl.listPapersCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}
