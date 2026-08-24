package com.example.mall.product.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.product.domain.entity.SpuInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SpuInfoServiceTest {
    @Autowired
    private ISpuInfoService spuInfoService;

    @Test
    public void testSave() {
        SpuInfo spuInfo = new SpuInfo();
        spuInfo.setSpuName("荣耀90");
        spuInfo.setDescription("荣耀90");
        spuInfoService.save(spuInfo);
    }

    @Test
    public void testByCondition() {
        LambdaQueryChainWrapper<SpuInfo> select = new LambdaQueryChainWrapper<>(spuInfoService.getBaseMapper());
        select.eq(SpuInfo::getSpuName, "荣耀90")
                .like(SpuInfo::getDescription, "荣耀")
                .one();
    }

    @Test
    public void testUpdateByCondition() {
        LambdaUpdateChainWrapper<SpuInfo> update = new LambdaUpdateChainWrapper<>(spuInfoService.getBaseMapper());
        update.eq(SpuInfo::getSpuName, "荣耀90")
                .like(SpuInfo::getDescription, "荣耀")
                .set(SpuInfo::getDescription, "128")
                .update();
    }

    @Test
    public void testDeleteByCondition() {
        LambdaQueryWrapper<SpuInfo> delete = new LambdaQueryWrapper<>();
        delete.eq(SpuInfo::getSpuName, "荣耀90")
                .like(SpuInfo::getDescription, "128");
        boolean result = spuInfoService.remove(delete);

    }
    @Test
    public void testPage(){
        LambdaQueryChainWrapper<SpuInfo> queryChainWrapper = new LambdaQueryChainWrapper<>(spuInfoService.getBaseMapper());
        Page<SpuInfo> page = new Page<>(1, 3);
        Page<SpuInfo> pageResult = queryChainWrapper
                .like(SpuInfo::getDescription, "电视")
                .select(SpuInfo::getId, SpuInfo::getSpuName, SpuInfo::getDescription)
                .page(page);
        System.out.println("总记录数：" + pageResult.getTotal());
        System.out.println("当前页码：" + pageResult.getCurrent());
        System.out.println("页面大小：" + pageResult.getSize());
        System.out.println("总页数：" + pageResult.getPages());
        System.out.println("结果集：" + pageResult.getRecords());

    }
}