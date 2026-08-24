package com.example.mall.product.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.product.domain.entity.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class CategoryServiceTest {
    @Autowired
    private ICategoryService categoryService;
//    @Test
//    public void testSave() {
//        Category category = new Category();
//        category.setName("笔记本");
//        category.setParentId(10);
//        categoryService.save(category);
//    }
//@ Test
//    public void testByCondition() {
//    LambdaQueryChainWrapper<Category> select = new LambdaQueryChainWrapper<>(categoryService.getBaseMapper());
//    select.eq(Category::getParentId, 10)
//            .like(Category::getName, "笔记本")
//            .list();
//}
//@ Test
//    public void testUpdateByCondition() {
//    LambdaUpdateChainWrapper<Category> update = new LambdaUpdateChainWrapper<>(categoryService.getBaseMapper());
//    update.eq(Category::getParentId, 10)
//            .like(Category::getName, "笔记本")
//            .set(Category::getParentId, 18)
//            .update();
//}
//@ Test
//    public void testDeleteByCondition() {
//    LambdaQueryWrapper<Category> delete = new LambdaQueryWrapper<>();
//    delete.eq(Category::getId, 445235202);
//    boolean result = categoryService.remove(delete);
//}
//@ Test
//    public void testPage(){
//    LambdaQueryChainWrapper<Category> queryChainWrapper = new LambdaQueryChainWrapper<>(categoryService.getBaseMapper());
//    Page<Category> page = new Page<>(1, 3);
//    Page<Category> pageResult = queryChainWrapper
//            .lt(Category::getParentId, 10)
//            .like(Category::getName, "手机")
//            .select(Category::getId, Category::getName, Category::getParentId)
//            .page(page);
//    System.out.println("总记录数：" + pageResult.getTotal());
//    System.out.println("总页数：" + pageResult.getPages());
//    System.out.println("当前页：" + pageResult.getCurrent());
//    System.out.println("每页记录数：" + pageResult.getSize());
//    System.out.println("数据：" + pageResult.getRecords());
//}
@Test
    public void listAll(){
        List<CategoryDTO> categoryDTOS = categoryService.listAll();
        System.out.println(categoryDTOS);
}
}
