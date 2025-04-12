package cn.botter.subject.infra.basic.es;

import lombok.Data;

import java.io.Serializable;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.infra.basic.es
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-04-03:20:45
 * @Description: 这是一个Es的索引信息类
 * @Version: 1.0
 */
@Data
public class EsIndexInfo implements Serializable {
    /**
     * 集群名称
     */
    private String clusterName;
    /**
     * 索引名称
     */
    private String indexName;
    /**
     *
     */

    public EsIndexInfo(String indexName, String clusterName) {
        this.indexName = indexName;
        this.clusterName = clusterName;
    }
}
