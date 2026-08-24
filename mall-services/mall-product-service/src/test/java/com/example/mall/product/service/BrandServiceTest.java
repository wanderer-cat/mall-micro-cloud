package com.example.mall.product.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.product.domain.entity.Brand;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BrandServiceTest {
    @Autowired
    private IBrandService brandService;

    @Test
    public void testSave() {
        Brand brand = new Brand();
        brand.setName("小米");
        brand.setLogo("https://www.baidu.com");
        brand.setImage("https://www.baidu.com");
        brand.setInitial("C");
        brandService.save(brand);

    }

    @Test
    public void testByCondition() {
        LambdaQueryChainWrapper<Brand> select = new LambdaQueryChainWrapper<>(brandService.getBaseMapper());
        select.lt(Brand::getSort, 100)
                .like(Brand::getName, "太")
                .one();
    }

    @Test
    public void testUpdateByCondition() {
        LambdaUpdateChainWrapper<Brand> update = new LambdaUpdateChainWrapper<>(brandService.getBaseMapper());
        update.lt(Brand::getSort, 100)
                .like(Brand::getName, "太")
                .set(Brand::getSort, 200)
                .update();
    }
    @Test
    public void testDeleteByCondition() {
        LambdaQueryWrapper<Brand> delete = new LambdaQueryWrapper<>();
        delete.eq(Brand::getId, 1435049986);
                boolean result = brandService.remove(delete);
    }
    @Test
    public void testPage(){
        LambdaQueryChainWrapper<Brand> queryChainWrapper = new LambdaQueryChainWrapper<>(brandService.getBaseMapper());
        Page<Brand> page = new Page<>(1, 3);
        Page<Brand> pageResult = queryChainWrapper
                .lt(Brand::getSort, 400)
                .select(Brand::getId, Brand::getName, Brand::getSort)
                .page(page);
        System.out.println("总记录数：" + pageResult.getTotal());
        System.out.println("当前页码：" + pageResult.getCurrent());
        System.out.println("页面大小：" + pageResult.getSize());
        System.out.println("总页数：" + pageResult.getPages());
        System.out.println("结果集：" + pageResult.getRecords());
    }


}
