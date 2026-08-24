package com.example.mall.product.service.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.product.domain.entity.Category;
import com.example.mall.product.mapper.CategoryMapper;
import com.example.mall.product.service.ICategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 商品类目 服务实现类
 * </p>
 *
 * @author lee
 * @since 2026-06-11
 */


@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {

    @Override
    public List<CategoryDTO> listLevelOne() {
        //创建条件构造器
        LambdaQueryChainWrapper<Category>query =new LambdaQueryChainWrapper<>(baseMapper);
        //拼接条件
        List<Category>list =query.isNull(Category::getParentId).list();
        //转换成DTO
        return JsonUtils.toList(list, CategoryDTO.class);

    }

    @Override
    public List<CategoryDTO> listChildren(Integer parentId) {
        //创建条件构造器
        LambdaQueryChainWrapper<Category>query =new LambdaQueryChainWrapper<>(baseMapper);
        //拼接条件
        List<Category>list = query.eq(Category::getParentId,parentId).list();
        //转换成DTO
        return JsonUtils.toList(list,CategoryDTO.class);
    }

    @Override
    public List<CategoryDTO> listAll() {
        //查询所有的一级分类
        List<CategoryDTO>firsts=listLevelOne();
        for(CategoryDTO first:firsts){
            //查询一级分类下的所有二级分类
            List<CategoryDTO>seconds=listChildren(first.getId());
            //封装二级分类
            first.setChildren(seconds);
            for (CategoryDTO second:seconds){
                //获取二级分类下的所有三级分类
                List<CategoryDTO>thirds=listChildren(second.getId());
                //封装三级分类
                second.setChildren(thirds);
            }
        }
        return firsts;
    }
}
