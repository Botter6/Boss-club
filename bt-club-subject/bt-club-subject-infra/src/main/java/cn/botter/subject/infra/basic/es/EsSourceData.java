package cn.botter.subject.infra.basic.es;

import lombok.Data;

import java.io.Serializable;
import java.util.Map;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.infra.basic.es
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-04-03:20:58
 * @Description: 描述
 * @Version: 1.0
 */
@Data
public class EsSourceData implements Serializable {
    /**
     * 唯一id
     */
    private String docId;
    /**
     * 封装的数据类型
     */
    private Map<String , Object> data;


}
