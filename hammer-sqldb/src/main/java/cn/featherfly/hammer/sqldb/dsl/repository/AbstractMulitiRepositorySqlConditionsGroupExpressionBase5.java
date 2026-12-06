
package cn.featherfly.hammer.sqldb.dsl.repository;

import cn.featherfly.common.db.builder.SqlBuilder;
import cn.featherfly.common.lang.Console;
import cn.featherfly.common.tuple.Tuple;
import cn.featherfly.hammer.config.dsl.ConditionConfig;
import cn.featherfly.hammer.expression.condition.GroupEndExpression;
import cn.featherfly.hammer.expression.condition.GroupExpression;
import cn.featherfly.hammer.sqldb.Constants;

/**
 * abstract muliti repository sql conditions group expression base5.
 *
 * @author zhongj
 * @param <C> condition expression
 * @param <L> logic expression
 * @param <T> filterable repository index tuple type
 * @param <C2> condition config
 * @param <S> repository sql relation
 * @param <B> sql builder
 */
public abstract class AbstractMulitiRepositorySqlConditionsGroupExpressionBase5<C extends GroupExpression<C, L>,
    L extends GroupEndExpression<C, L>, T extends Tuple, C2 extends ConditionConfig<C2>,
    S extends RepositorySqlRelation<S, B>, B extends SqlBuilder>
    extends AbstractMulitiRepositorySqlConditionsGroupExpressionBase4<C, L, T, C2, S, B>
//    implements RepositoryBetweenExpressionBase5<C, L>, RepositoryNotBetweenExpressionBase5<C, L> //
//    , RepositoryContainsExpressionBase5<C, L>, RepositoryNotContainsExpressionBase5<C, L> //
//    , RepositoryEndWithExpressionBase5<C, L>, RepositoryNotEndWithExpressionBase5<C, L>//
//    , RepositoryEqualsExpressionBase5<C, L>, RepositoryNotEqualsExpressionBase5<C, L> //
//    , RepositoryGreatEqualsExpressionBase5<C, L>, RepositoryGreatThanExpressionBase5<C, L> //
//    , RepositoryInExpressionBase5<C, L>, RepositoryNotInExpressionBase5<C, L> //
//    , RepositoryIsNotNullExpressionBase5<C, L>, RepositoryIsNullExpressionBase5<C, L> //
//    , RepositoryLessEqualsExpressionBase5<C, L>, RepositoryLessThanExpressionBase5<C, L> //
//    , RepositoryStartWithExpressionBase5<C, L>, RepositoryNotStartWithExpressionBase5<C, L> //
//    , RepositoryLikeExpressionBase5<C, L>, RepositoryNotLikeExpressionBase5<C, L> //
// 这里注释掉是为了编译速度
/* , RepositoryFieldExpression<C, L> */ {

    /** The repository alias 5. */
    protected final String repositoryAlias5;

    /**
     * Instantiates a new abstract muliti repository sql conditions group
     * expression base 5.
     *
     * @param parent the parent
     * @param index the index
     * @param repositoryRelation the repository relation
     */
    protected AbstractMulitiRepositorySqlConditionsGroupExpressionBase5(L parent, int index, S repositoryRelation) {
        super(parent, index, repositoryRelation);
        repositoryAlias5 = repositoryRelation.getRepositoryRelation(4).getRepositoryAlias();
        if (Constants.DEBUG) {
            Console.log("{} end at time {}", this.getClass().getName(), System.currentTimeMillis());
        }
    }

    // ********************************************************************
    // private method
    // ********************************************************************

    // ********************************************************************
    // protected method
    // ********************************************************************
}
