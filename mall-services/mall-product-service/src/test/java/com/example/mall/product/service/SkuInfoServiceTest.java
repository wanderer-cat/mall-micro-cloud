package com.example.mall.product.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.product.domain.entity.SkuInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Service;

@SpringBootTest
@Service
public class SkuInfoServiceTest {

    @Autowired
    private ISkuInfoService skuInfoService;
  @Test
    public void testSave() {
      SkuInfo skuInfo = new SkuInfo();
      skuInfo.setSpuId(1L);
      skuInfo.setPrice(100.0);
      skuInfo.setSkuName("测试商品");
      skuInfoService.save(skuInfo);
  }
   @ Test
   public void testListByCondition() {
      //1.构建条件构造器
       LambdaQueryChainWrapper<SkuInfo> query = new LambdaQueryChainWrapper<>(skuInfoService.getBaseMapper());
       //2.添加条件 ,//类别=61
       query.eq(SkuInfo::getCategoryId, 61L)
               //价格<5000
       .lt(SkuInfo::getPrice, 5000.0)
               //品牌是小米
               .eq(SkuInfo::getBrandName, "小米")
               .like(SkuInfo::getSkuName, "冰雾白")
               .list();
   }
   @ Test
    public void testUpdateByCondition() {
       //1.构建条件构造器
       LambdaUpdateChainWrapper<SkuInfo> update = new LambdaUpdateChainWrapper<>(skuInfoService.getBaseMapper());
       update.eq(SkuInfo::getCategoryId, 61L)
               //价格<5000
               .lt(SkuInfo::getPrice, 5000.0)
               //品牌是小米
               .eq(SkuInfo::getBrandName, "小米")
               .like(SkuInfo::getSkuName, "冰雾白")
               .set(SkuInfo::getNum, 2000)
               .update();
   }
    @Test
    // 测试分页查询
    public void testPage() {
        // 创建条件构造器
        LambdaQueryChainWrapper<SkuInfo> queryChainWrapper =
                new LambdaQueryChainWrapper<>(skuInfoService.getBaseMapper());
        // 创建分页对象
        Page<SkuInfo> page = new Page<>(1, 3);
        Page<SkuInfo> pageResult = queryChainWrapper
                .eq(SkuInfo::getCategoryId, 61)
                .ge(SkuInfo::getPrice, 5000)
                .select(SkuInfo::getId, SkuInfo::getSkuName, SkuInfo::getPrice)
                .page(page);
        System.out.println("总记录数：" + pageResult.getTotal());
        System.out.println("当前页码：" + pageResult.getCurrent());
        System.out.println("页面大小：" + pageResult.getSize());
        System.out.println("总页数：" + pageResult.getPages());
        System.out.println("结果集：" + pageResult.getRecords());
    }
}
