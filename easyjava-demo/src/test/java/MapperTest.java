
import com.easyjava.RunDemoApplication;
import com.easyjava.entity.po.ProductInfo;
import com.easyjava.entity.query.ProductInfoQuery;
import com.easyjava.mappers.ProductInfoMappers;
import org.springframework.test.context.junit4.SpringRunner;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@SpringBootTest(classes = RunDemoApplication.class)
@RunWith(SpringRunner.class)
public class MapperTest {

    @Resource
    private ProductInfoMappers<ProductInfo, ProductInfoQuery> productInfoMappers;
    @Test
    public void selectList(){
       List<ProductInfo> dataList = productInfoMappers.selectList(new ProductInfoQuery());
        for (ProductInfo productInfo : dataList){
            System.out.println(productInfo);
        }

        Integer count = productInfoMappers.selectCount(new ProductInfoQuery());
        System.out.println(count);

    }

    @Test
    public void insert(){
        ProductInfo productInfo = new ProductInfo();
        productInfo.setCode("12333");
        productInfo.setSkuType(7);
        productInfo.setColorType(9);
        productInfo.setCreateTime(new Date());
        productInfo.setCreateDate(new Date());
        this.productInfoMappers.insert(productInfo);
        System.out.println(productInfo.getId());
    }

    @Test
    public void insertBatch(){
        List<ProductInfo> productInfoList = new ArrayList<>();
        ProductInfo productInfo = new ProductInfo();
        productInfo.setCreateTime(new Date());
        productInfo.setCode("0000004");
        productInfoList.add(productInfo);

        productInfo = new ProductInfo();
        productInfo.setCreateTime(new Date());
        productInfo.setCode("0000003");
        productInfoList.add(productInfo);

        productInfoMappers.insertBatch(productInfoList);
    }

    @Test
    public void insertOrUpdateBatch(){
        List<ProductInfo> productInfoList = new ArrayList<>();
        ProductInfo productInfo = new ProductInfo();
        productInfo.setCreateTime(new Date());
        productInfo.setProductName("name0004");
        productInfo.setCode("0000004");
        productInfoList.add(productInfo);

        productInfo = new ProductInfo();
        productInfo.setCreateTime(new Date());
        productInfo.setCode("0000003");
        productInfo.setProductName("name0003");
        productInfoList.add(productInfo);

        productInfoMappers.insertOrUpdateBatch(productInfoList);
    }

    @Test
    public void selectByKey(){
        ProductInfo productInfo1 = productInfoMappers.selectById(18);
        ProductInfo productInfo2 = productInfoMappers.selectByCode("0000004");
        ProductInfo productInfo3 = productInfoMappers.selectBySkuTypeAndColorType(7, 9);
        System.out.println(productInfo1);
        System.out.println(productInfo2);
        System.out.println(productInfo3);
    }

    @Test
    public void updateByKey(){
        ProductInfo productInfo = new ProductInfo();
        productInfo.setProductName("update by 18");
        productInfoMappers.updateById(productInfo, 18);

        productInfo = new ProductInfo();
        productInfo.setProductName("update by 0000003");
        productInfoMappers.updateByCode(productInfo, "0000003");
    }

    @Test
    public void deleteByKey(){
        productInfoMappers.deleteById(18);
        productInfoMappers.deleteByCode("0000003");
        productInfoMappers.deleteBySkuTypeAndColorType(7, 9);
    }
}
