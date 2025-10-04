package com.api.algorithm;

import cn.hutool.core.text.StrPool;
import cn.hutool.core.util.StrUtil;
import com.google.common.collect.Range;
import lombok.extern.log4j.Log4j2;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 按月分表的 Sharding 算法
 *
 * @author wangp
 */
@Log4j2
public class DateShardingAlgorithm implements StandardShardingAlgorithm<LocalDateTime> {

    private static final String TABLE_NAME_DATE_FORMAT = "yyyyMMdd";

    @Override
    public String doSharding(Collection<String> availableTargetNames, PreciseShardingValue<LocalDateTime> shardingValue) {
        String logicTableName = shardingValue.getLogicTableName();
        LocalDateTime createTimeDate = shardingValue.getValue();
        String date = createTimeDate.format(DateTimeFormatter.ofPattern(TABLE_NAME_DATE_FORMAT));
        return StrUtil.join(StrPool.UNDERLINE, logicTableName, date);
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames, RangeShardingValue<LocalDateTime> shardingValue) {
        String logicTableName = shardingValue.getLogicTableName();
        Range<LocalDateTime> valueRange = shardingValue.getValueRange();
        LocalDateTime lowerEndPoint = valueRange.lowerEndpoint();
        LocalDateTime upperEndPoint = valueRange.upperEndpoint();

        List<String> tableNameList=new ArrayList<>();


        String date = lowerEndPoint.format(DateTimeFormatter.ofPattern(TABLE_NAME_DATE_FORMAT));
        String tableName = StrUtil.join(StrPool.UNDERLINE, logicTableName, date);
        return Arrays.asList(tableName);
    }

    @Override
    public Properties getProps() {
        return null;
    }

    @Override
    public void init(Properties properties) {

    }
}

