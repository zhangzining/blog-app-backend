package com.zll.onlineExam.dao.impl;

import com.zll.onlineExam.dao.BaseDao;
import com.zll.onlineExam.dao.NoteDao;
import com.zll.onlineExam.exceptions.MyDaoException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Repository
@Transactional
public class NoteDaoImpl extends BaseDao implements NoteDao {
    @Override
    public void addNote(Map in) {
        int i = sqlTemplate.insert("NoteDaoImpl.addNote",in);
        if (i<1){
            throw new MyDaoException("插入笔记记录失败");
        }
    }

    @Override
    public void updateNote(Map in) {
        int i = sqlTemplate.update("NoteDaoImpl.updateNote",in);
        if (i<1){
            throw new MyDaoException("更新笔记记录失败");
        }
    }

    @Override
    public List<Map> listNote(Map in) {
        List<Map> list = sqlTemplate.selectList("NoteDaoImpl.listNotes",in);
        return list;
    }

    @Override
    public int listNotesCount(Map in) {
        List<Map> list = sqlTemplate.selectList("NoteDaoImpl.listNotesCount",in);
        if (list.size() < 1){
            return 0;
        }
        return Integer.parseInt(list.get(0).get("count").toString());
    }
}