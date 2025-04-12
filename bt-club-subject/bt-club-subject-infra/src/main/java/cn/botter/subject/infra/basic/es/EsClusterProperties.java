package cn.botter.subject.infra.basic.es;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @BelongsProject: bo-club
 * @BelongsPackage: cn.botter.subject.infra.basic.es
 * @Author: 爱写Bug的Botter
 * @CreateTime: 2025-04-03:20:38
 * @Description: 描述
 * @Version: 1.0
 */
@Component
@ConfigurationProperties(prefix = "es.cluster")
@Data
public class EsClusterProperties {

    private List<EsClusterConfig> esConfigs = new ArrayList<>();
}
