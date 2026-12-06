package cn.featherfly.hammer.expression.query.sort;

import java.util.List;

import cn.featherfly.common.lang.CollectionUtils;
import cn.featherfly.common.operator.SortOperator;
import cn.featherfly.hammer.expression.condition.Expression;

/**
 * sort expression.
 *
 * @author zhongj
 * @param <S> the generic type
 */
public interface SortExpression<S extends SortedExpression<S>> extends Expression {

    /**
     * Order.
     *
     * @param order the order
     * @param names the names
     * @return the s
     */
    default S order(SortOperator order, String... names) {
        switch (order) {
            case DESC:
                return desc(names);
            default:
                return asc(names);
        }
    }

    /**
     * add asc field.
     *
     * @param names 名称
     * @return this
     */
    S asc(String... names);

    /**
     * add asc field.
     *
     * @param names 名称
     * @return this
     */
    default S asc(List<String> names) {
        return asc(CollectionUtils.toArray(names, String.class));
    }

    /**
     * add desc field.
     *
     * @param names 名称
     * @return this
     */
    S desc(String... names);

    /**
     * add desc field.
     *
     * @param names 名称
     * @return this
     */
    default S desc(List<String> names) {
        return desc(CollectionUtils.toArray(names, String.class));
    }

}