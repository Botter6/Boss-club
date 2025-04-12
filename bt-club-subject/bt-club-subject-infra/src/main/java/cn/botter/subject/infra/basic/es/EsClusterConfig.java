package cn.botter.subject.infra.basic.es;

import lombok.Data;

import java.io.Serializable;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.infra.basic.es
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-04-03:20:35
 * @Description: 这是一个集群配置类
 * @Version: 1.0
 */
@Data
public class EsClusterConfig implements Serializable {
    /**
     * 集群名称
     */
    private String name;
    /**
     * 节点名称
     */
    private String nodes;



}
