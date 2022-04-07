package com.zll.onlineExam.service.impl;

import com.zll.onlineExam.dao.ProductionDao;
import com.zll.onlineExam.dao.UserDao;
import com.zll.onlineExam.enums.MsgCode;
import com.zll.onlineExam.pojo.dto.PageDto;
import com.zll.onlineExam.pojo.in.UserDtoIn;
import com.zll.onlineExam.pojo.out.ProductionDtoOut;
import com.zll.onlineExam.pojo.out.UserDtoOut;
import com.zll.onlineExam.property.MyProperties;
import com.zll.onlineExam.service.ProductionService;
import com.zll.onlineExam.util.BeanConvertUtil;
import com.zll.onlineExam.constant.ServiceConstant;
import com.zll.onlineExam.pojo.Resp;
import com.zll.onlineExam.pojo.in.ProductionDtoIn;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ProductionServiceImpl implements ProductionService {
    private final Logger logger = LoggerFactory.getLogger(ProductionServiceImpl.class);

    @Autowired
    private ProductionDao productionDao;
    @Autowired
    private UserDao userDao;

    @Autowired
    private MyProperties properties;

    @Override
    public Resp<Void> addProduction(ProductionDtoIn in) {
        Resp<Void> resp = new Resp<>();

        productionDao.addProduction(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> updateProduction(ProductionDtoIn in) {
        Resp<Void> resp = new Resp<>();

        productionDao.updateProduction(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<Void> deleteProduction(ProductionDtoIn in) {
        Resp<Void> resp = new Resp<>();

        in.setStatus(ServiceConstant.STATUS_INVALID);

        productionDao.updateProduction(BeanConvertUtil.beanCovertMap(in));
        return resp;
    }

    @Override
    public Resp<List<ProductionDtoOut>> listProductions(ProductionDtoIn in) {
        Resp<List<ProductionDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }


        int count = productionDao.listProductionsCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> users = productionDao.listProductions(BeanConvertUtil.beanCovertMap(in));
            List<ProductionDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(users, ProductionDtoOut.class);
            dtoOuts.forEach(item->{
                if (StringUtils.isNotBlank(item.getPictures())){
                    List<String> picList = new ArrayList<>();
                    String pics = item.getPictures();
                    String[] strings = pics.split(",");
                    for(String pic :strings){
                        if (!"".equals(pic)){
                            picList.add(pic);
                        }
                    }
                    item.setPictureList(picList);
                }
            });
            resp.setData(dtoOuts);
        }else{
            resp.setData(new ArrayList<>());
        }

        resp.setTotal(count);
        if (in.getPage() != PageDto.DEFAULT_PAGE) {
            resp.setRecords((int) Math.ceil((double) count / (double) in.getRow()));
            resp.setPage(in.getPage());
            resp.setRow(in.getRow());
        }
        return resp;
    }

    @Override
    public Resp<List<ProductionDtoOut>> listUserProduction(ProductionDtoIn in) {
        Resp<List<ProductionDtoOut>> resp = new Resp<>();
        if (in.getPage() != PageDto.DEFAULT_PAGE){
            if (in.getRow() == PageDto.DEFAULT_PAGE){
                in.setPage(PageDto.DEFAULT_PAGE);
            }else{
                in.setPage((in.getPage() - 1) * in.getRow());
            }
        }


        int count = productionDao.listUserProductionsCount(BeanConvertUtil.beanCovertMap(in));
        if (count > 0){
            List<Map> users = productionDao.listUserProductions(BeanConvertUtil.beanCovertMap(in));
            List<ProductionDtoOut> dtoOuts = BeanConvertUtil.covertBeanList(users, ProductionDtoOut.class);
            dtoOuts.forEach(item->{
                if (StringUtils.isNotBlank(item.getPictures())){
                    List<String> picList = new ArrayList<>();
                    String pics = item.getPictures();
                    String[] strings = pics.split(",");
                    for(String pic :strings){
                        if (!"".equals(pic)){
                            picList.add(pic);
                        }
                    }
                    item.setPictureList(picList);
                }
            });
            resp.setData(dtoOuts);
        }else{
            resp.setData(new ArrayList<>());
        }

        resp.setTotal(count);
        if (in.getPage() != PageDto.DEFAULT_PAGE) {
            resp.setRecords((int) Math.ceil((double) count / (double) in.getRow()));
            resp.setPage(in.getPage());
            resp.setRow(in.getRow());
        }
        return resp;
    }

    @Override
    public Resp<Void> exchangeProduction(ProductionDtoIn in) {
        Resp<Void> resp = new Resp<>();
        // 校验用户
        UserDtoIn userDtoIn = new UserDtoIn();
        userDtoIn.setUid(in.getUid());
        UserDtoOut userDtoOut = null;
        int userCount = userDao.listUsersCount(BeanConvertUtil.beanCovertMap(in));
        if(userCount > 0){
            List<UserDtoOut> userDtoOuts = BeanConvertUtil.covertBeanList(userDao.listUsers(BeanConvertUtil.beanCovertMap(userDtoIn)),UserDtoOut.class);
            userDtoOut = userDtoOuts.get(0);
            if (Integer.parseInt(userDtoOut.getScore()) < in.getExchangeScore()){
                throw new IllegalArgumentException("积分不足");
            }
        }else{
            return new Resp<>(MsgCode.MSG_USER_NOT_EXIST);
        }
        // 校验商品
        ProductionDtoOut production = null;
        ProductionDtoIn productionDtoIn = new ProductionDtoIn();
        productionDtoIn.setPid(in.getPid());
        int productionCount = productionDao.listProductionsCount(BeanConvertUtil.beanCovertMap(in));
        if(productionCount > 0){
            List<ProductionDtoOut> productionDtoOuts = BeanConvertUtil.covertBeanList(productionDao.listProductions(BeanConvertUtil.beanCovertMap(productionDtoIn)),ProductionDtoOut.class);
            production = productionDtoOuts.get(0);
            if (production.getStock() == 0){
                throw new IllegalArgumentException("库存不足");
            }else{
                // 更新库存
                production.setStock(production.getStock()-1);
                productionDao.updateProduction(BeanConvertUtil.beanCovertMap(in));
            }
        }else{
            throw new IllegalArgumentException("商品不存在");
        }
        // 校验记录
        int exchangeCount = productionDao.listUserProductionsCount(BeanConvertUtil.beanCovertMap(in));
        if (exchangeCount > 0){
            throw new IllegalArgumentException("重复的记录");
        }
        // 添加兑换记录
        productionDao.addExchangeProduction(BeanConvertUtil.beanCovertMap(in));
        userDtoIn.setScore(String.valueOf(Integer.parseInt(userDtoOut.getScore())-in.getExchangeScore()));
        userDao.updateUser(BeanConvertUtil.beanCovertMap(userDtoIn));
        return resp;
    }
}
