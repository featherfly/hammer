
package cn.featherfly.hammer.sqldb.dsl.repository;

import cn.featherfly.common.db.builder.SqlBuilder;
import cn.featherfly.common.lang.Console;
import cn.featherfly.common.tuple.Tuple;
import cn.featherfly.hammer.config.dsl.ConditionConfig;
import cn.featherfly.hammer.expression.condition.GroupEndExpression;
import cn.featherfly.hammer.expression.condition.GroupExpression;
import cn.featherfly.hammer.sqldb.Constants;

/**
 * abstract muliti repository sql conditions group expression base2.
 *
 * @author zhongj
 * @param <C> condition expression
 * @param <L> logic expression
 * @param <T> filterable repository index tuple type
 * @param <C2> condition config
 * @param <S> repository sql relation
 * @param <B> sql builder
 */
public abstract class AbstractMulitiRepositorySqlConditionsGroupExpressionBase2<C extends GroupExpression<C, L>,
    L extends GroupEndExpression<C, L>, T extends Tuple, C2 extends ConditionConfig<C2>,
    S extends RepositorySqlRelation<S, B>, B extends SqlBuilder>
    extends AbstractMulitiRepositorySqlConditionsGroupExpressionBase<C, L, T, C2, S, B>
//    implements RepositoryBetweenExpressionBase2<C, L>, RepositoryNotBetweenExpressionBase2<C, L> //
//    , RepositoryContainsExpressionBase2<C, L>, RepositoryNotContainsExpressionBase2<C, L> //
//    , RepositoryEndWithExpressionBase2<C, L>, RepositoryNotEndWithExpressionBase2<C, L>//
//    , RepositoryEqualsExpressionBase2<C, L>, RepositoryNotEqualsExpressionBase2<C, L> //
//    , RepositoryGreatEqualsExpressionBase2<C, L>, RepositoryGreatThanExpressionBase2<C, L> //
//    , RepositoryInExpressionBase2<C, L>, RepositoryNotInExpressionBase2<C, L> //
//    , RepositoryIsNotNullExpressionBase2<C, L>, RepositoryIsNullExpressionBase2<C, L> //
//    , RepositoryLessEqualsExpressionBase2<C, L>, RepositoryLessThanExpressionBase2<C, L> //
//    , RepositoryStartWithExpressionBase2<C, L>, RepositoryNotStartWithExpressionBase2<C, L> //
//    , RepositoryLikeExpressionBase2<C, L>, RepositoryNotLikeExpressionBase2<C, L> //
// 这里注释掉是为了编译速度
/* , RepositoryFieldExpression<C, L> */ {

    /** The repository alias 2. */
    protected final String repositoryAlias2;

    /**
     * Instantiates a new abstract muliti repository sql conditions group
     * expression base 2.
     *
     * @param parent the parent
     * @param index the index
     * @param repositoryRelation the repository relation
     */
    protected AbstractMulitiRepositorySqlConditionsGroupExpressionBase2(L parent, int index, S repositoryRelation) {
        super(parent, index, repositoryRelation);
        repositoryAlias2 = repositoryRelation.getRepositoryRelation(1).getRepositoryAlias();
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
