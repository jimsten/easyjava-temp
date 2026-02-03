package com.easyjava.service.impl;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import com.easyjava.enums.DateTimePatternEnum;
import com.easyjava.utils.DateUtils;
import com.easyjava.entity.query.SimplePage;
import com.easyjava.entity.po.ProductInfo;
import com.easyjava.entity.query.ProductInfoQuery;
import com.easyjava.enums.PageSize;
import com.easyjava.mappers.ProductInfoMappers;
import com.easyjava.entity.vo.PaginationResultVO;
import com.easyjava.service.ProductInfoService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
/**
 * @Description 商品信息表Service
 * @author: 汸铭
 * @Date:2026/02/04
 */
@Service("productInfoService")
public class ProductInfoServiceImpl implements ProductInfoService{

	@Resource
	private ProductInfoMappers<ProductInfo,ProductInfoQuery>productInfoMappers;

	/**
	* 根据条件查询列表
	*/
	public List<ProductInfo> findListByParam(ProductInfoQuery query) {
		return this.productInfoMappers.selectList(query);
	}

	/**
	* 根据条件查询数量
	*/
	public Integer findCountByParam(ProductInfoQuery query) {
		return this.productInfoMappers.selectCount(query);
	}

	/**
	* 分页查询
	*/
	public PaginationResultVO<ProductInfo> findListByPage(ProductInfoQuery query) {
		Integer count = this.findCountByParam(query);
		Integer pageSize = query.getPageSize() == null?PageSize.SIZE15.getSize():query.getPageSize();
		SimplePage page = new SimplePage(query.getPageNo(), count, pageSize);
		query.setSimplePage(page);
		List<ProductInfo> list = this.findListByParam(query);
		PaginationResultVO<ProductInfo> result = new PaginationResultVO<>(count, page.getPageSize() ,page.getPageNo(), page.getPageTotal(),list);
		return result;
	}

	/**
	* 新增
	*/
	public Integer add(ProductInfo bean) {
		return this.productInfoMappers.insert(bean);
	}

	/**
	* 批量新增
	*/
	public Integer addBatch(List<ProductInfo> listBean) {
		if(listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.productInfoMappers.insertBatch(listBean);
	}

	/**
	* 批量新增或修改
	*/
	public Integer addOrUpdateBatch(List<ProductInfo> listBean) {
		if(listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.productInfoMappers.insertOrUpdateBatch(listBean);
	}

	/**
	* 根据Id查询
	*/
	public ProductInfo getProductInfoById(Integer id){
		return this.productInfoMappers.selectById(id);
	}

	/**
	* 根据Id更新
	*/
	public Integer updateProductInfoById( ProductInfo bean, Integer id) {
		return this.productInfoMappers.updateById(bean,id);
	}

	/**
	* 根据Id删除
	*/
	public Integer deleteProductInfoById(Integer id){
		return this.productInfoMappers.deleteById(id);
	}

	/**
	* 根据Code查询
	*/
	public ProductInfo getProductInfoByCode(String code){
		return this.productInfoMappers.selectByCode(code);
	}

	/**
	* 根据Code更新
	*/
	public Integer updateProductInfoByCode( ProductInfo bean, String code) {
		return this.productInfoMappers.updateByCode(bean,code);
	}

	/**
	* 根据Code删除
	*/
	public Integer deleteProductInfoByCode(String code){
		return this.productInfoMappers.deleteByCode(code);
	}

	/**
	* 根据SkuTypeAndColorType查询
	*/
	public ProductInfo getProductInfoBySkuTypeAndColorType(Integer skuType, Integer colorType){
		return this.productInfoMappers.selectBySkuTypeAndColorType(skuType, colorType);
	}

	/**
	* 根据SkuTypeAndColorType更新
	*/
	public Integer updateProductInfoBySkuTypeAndColorType( ProductInfo bean, Integer skuType, Integer colorType) {
		return this.productInfoMappers.updateBySkuTypeAndColorType(bean,skuType, colorType);
	}

	/**
	* 根据SkuTypeAndColorType删除
	*/
	public Integer deleteProductInfoBySkuTypeAndColorType(Integer skuType, Integer colorType){
		return this.productInfoMappers.deleteBySkuTypeAndColorType(skuType, colorType);
	}


}