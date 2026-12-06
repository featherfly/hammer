
package cn.featherfly.hammer.expression.repository.condition.newv;

import java.util.function.Consumer;

import cn.featherfly.common.function.SiConsumer;
import cn.featherfly.common.tuple.Tuple6;
import cn.featherfly.hammer.expression.condition.ConditionExpression;
import cn.featherfly.hammer.expression.condition.LogicExpression;

/**
 * repository not end with expression6 .
 *
 * @author zhongj
 * @param <C> the generic type
 * @param <L> the generic type
 */
public interface RepositoryNotEndWithExpression6<C extends ConditionExpression, L extends LogicExpression<C, L>>
    extends RepositoryNotEndWithExpression<C, L> {

    /**
     * not end with.
     *
     * @param notEndWithExpressions the not end with expressions
     * @return the LogicExpression
     */
    L newv(Consumer<Tuple6<NotEndWithRepositoryExpression, NotEndWithRepositoryExpression,
        NotEndWithRepositoryExpression, NotEndWithRepositoryExpression, NotEndWithRepositoryExpression,
        NotEndWithRepositoryExpression>> notEndWithExpressions);

    /**
     * not end with.
     *
     * @param notEndWithExpressions the not end with expressions
     * @return the LogicExpression
     */
    L newv(SiConsumer<NotEndWithRepositoryExpression, NotEndWithRepositoryExpression, NotEndWithRepositoryExpression,
        NotEndWithRepositoryExpression, NotEndWithRepositoryExpression,
        NotEndWithRepositoryExpression> notEndWithExpressions);
}