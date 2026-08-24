package com.example.mall.product.service.impl;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.example.mall.api.product.dto.BrandDTO;
import com.example.mall.api.product.dto.CategoryDTO;
import com.example.mall.common.util.JsonUtils;
import com.example.mall.product.domain.entity.Brand;
import com.example.mall.product.domain.entity.CategoryBrand;
import com.example.mall.product.mapper.CategoryBrandMapper;
import com.example.mall.product.service.IBrandService;
import com.example.mall.product.service.ICategoryBrandService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.mall.product.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author lee
 * @since 2026-06-11
 */
@Service
public class CategoryBrandServiceImpl extends ServiceImpl<CategoryBrandMapper, CategoryBrand> implements ICategoryBrandService {
@Autowired
private IBrandService brandService;
@Autowired
private ICategoryService categoryService;
    @Override
    public List<BrandDTO> listByFirstCategoryId(Integer categoryId) {
        //1.查询该类别下的所有二级类别id
        List<Integer>categoryIds =categoryService.listChildren(categoryId).stream()
                .map(CategoryDTO::getId)
                .toList();
        //2.根据二级类别id查询所有品牌
        List <BrandDTO>brandDTOS=categoryIds.stream()
                .flatMap(id-> listBySecondCategoryId(id).stream())
                .distinct()
                .collect(Collectors.toList());
        return brandDTOS;
    }

    @Override
    public List<BrandDTO> listBySecondCategoryId(Integer categoryId) {
        //1.查询二级类别下的所有三级类别id
       List<CategoryDTO>categoryDTOS =categoryService.listChildren(categoryId);
       List<Integer>categoryIds = categoryDTOS.stream()
                .map(CategoryDTO::getId)
                .toList();
       //2.根据三级类别id查询所有品牌
        List <BrandDTO>brandDTOS=categoryIds.stream()
                .flatMap(id-> listByThirdCategoryId(id).stream())
                .distinct()
                .collect(Collectors.toList());
        return brandDTOS;
    }

    @Override
    public List<BrandDTO> listByThirdCategoryId(Integer categoryId) {
        //1.查询该类型下的所有品牌
        //条件构造器
        LambdaQueryChainWrapper<CategoryBrand> query =
                new LambdaQueryChainWrapper<>(baseMapper);
        //查询该类型下的所有品牌
        List<CategoryBrand> categoryBrands = query
                .eq(CategoryBrand::getCategoryId, categoryId)
                .list();
        //提前品牌id
        List<Integer> brandIds = categoryBrands.stream()
                .map(CategoryBrand::getBrandId)
                .toList();
        //2.按品牌id去查询品牌信息
        //条件构造器
        LambdaQueryChainWrapper<Brand> brandQuery =
                new LambdaQueryChainWrapper<>(brandService.getBaseMapper());
        //按品牌id查询品牌信息
        List<Brand> brands = brandQuery.in(Brand::getId, brandIds).list();
        //转换成DTO
        return JsonUtils.toList(brands, BrandDTO.class);

    }
}
