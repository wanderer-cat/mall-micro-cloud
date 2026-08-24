package com.example.mall.product.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.product.dto.BrandDTO;
import com.example.mall.product.domain.entity.CategoryBrand;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class CategoryBrandServiceTest {
    @Autowired
    private ICategoryBrandService categoryBrandService;
//    @Test
//    public void testSave() {
//        CategoryBrand categoryBrand = new CategoryBrand();
//        categoryBrand.setCategoryId(1);
//        categoryBrand.setBrandId(1);
//        categoryBrandService.save(categoryBrand);
//        System.out.println(categoryBrand);
//    }
//@ Test
//public void testByCondition() {
//        LambdaQueryChainWrapper<CategoryBrand> select = new LambdaQueryChainWrapper<>(categoryBrandService.getBaseMapper());
//        select.eq(CategoryBrand::getCategoryId, 1)
//                .eq(CategoryBrand::getBrandId, 1)
//                .one();
//}
//@ Test
//    public void testUpdateByCondition() {
//        LambdaUpdateChainWrapper<CategoryBrand> update = new LambdaUpdateChainWrapper<>(categoryBrandService.getBaseMapper());
//        update.eq(CategoryBrand::getCategoryId, 1)
//                .eq(CategoryBrand::getBrandId, 1)
//                .set(CategoryBrand::getBrandId, 2)
//                .update();
//            }
//            @ Test
//    public void testDeleteByCondition() {
//        LambdaQueryWrapper<CategoryBrand> delete = new LambdaQueryWrapper<>();
//        delete.eq(CategoryBrand::getCategoryId, 1)
//                .eq(CategoryBrand::getBrandId, 2);
//        boolean result = categoryBrandService.remove(delete);
//        System.out.println(result);
//            }
//            @ Test
//    public void testPage(){
//        LambdaQueryChainWrapper<CategoryBrand> queryChainWrapper = new LambdaQueryChainWrapper<>(categoryBrandService.getBaseMapper());
//        Page<CategoryBrand> page = new Page<>(1, 4);
//        Page<CategoryBrand> pageResult = queryChainWrapper
//                .eq(CategoryBrand::getBrandId, 1)
//                .lt(CategoryBrand::getCategoryId, 100)
//                .select(CategoryBrand::getCategoryId, CategoryBrand::getBrandId)
//                .page(page);
//        System.out.println("总记录数：" + pageResult.getTotal());
//        System.out.println("当前页码：" + pageResult.getCurrent());
//        System.out.println("页面大小：" + pageResult.getSize());
//        System.out.println("总页数：" + pageResult.getPages());
//        System.out.println("结果集：" + pageResult.getRecords());
//            }
            @ Test
    public void testListByFirstCategoryId(){
        List<BrandDTO>brandDTOS =categoryBrandService.listByFirstCategoryId(2);
        System.out.println(brandDTOS);
            }
}
