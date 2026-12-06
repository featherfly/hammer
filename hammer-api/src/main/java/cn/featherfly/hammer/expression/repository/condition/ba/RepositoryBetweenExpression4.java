
package cn.featherfly.hammer.expression.repository.condition.ba;

import java.util.function.Consumer;

import cn.featherfly.common.function.FoConsumer;
import cn.featherfly.common.tuple.Tuple4;
import cn.featherfly.hammer.expression.condition.ConditionExpression;
import cn.featherfly.hammer.expression.condition.LogicExpression;

/**
 * repository between expression4 .
 *
 * @author zhongj
 * @param <C> the generic type ConditionExpression
 * @param <L> the generic type LogicExpression
 */
public interface RepositoryBetweenExpression4<C extends ConditionExpression, L extends LogicExpression<C, L>>
    extends RepositoryBetweenExpression<C, L> {

    /**
     * between and.
     *
     * @param betweenExpressions the between expressions
     * @return the LogicExpression
     */
    L ba(Consumer<Tuple4<BetweenRepositoryExpression, BetweenRepositoryExpression, BetweenRepositoryExpression,
        BetweenRepositoryExpression>> betweenExpressions);

    /**
     * between and.
     *
     * @param betweenExpressions the between expressions
     * @return the LogicExpression
     */
    L ba(FoConsumer<BetweenRepositoryExpression, BetweenRepositoryExpression, BetweenRepositoryExpression,
        BetweenRepositoryExpression> betweenExpressions);
}