package com.example.mall.service.impl;

import com.example.mall.common.annotation.Login4j;
import com.example.mall.service.IAsecptService;
import org.springframework.stereotype.Service;

/**
 * TODO
 *
 * @version 1.0
 * @Author lee
 * @Since 1.0
 * @date 2026/7/10
 */
@Service
public class AsecptServiceImpl implements IAsecptService {

    @Override

    public void saveData() {
        System.out.println("保存数据");
    }

    @Override

    public void updateData() {
        System.out.println("更新数据");
    }

    @Override
    public void deleteData() {
        int i=1/0;
        System.out.println("删除数据");
    }

    @Override
    @Login4j
    public int query(int x, int y) {
      System.out.println("查询数据");
      return x+y;
    }
}
