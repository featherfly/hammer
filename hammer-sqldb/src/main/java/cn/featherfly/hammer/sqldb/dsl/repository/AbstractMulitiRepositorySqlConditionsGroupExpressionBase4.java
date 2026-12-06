
package cn.featherfly.hammer.sqldb.dsl.repository;

import cn.featherfly.common.db.builder.SqlBuilder;
import cn.featherfly.common.lang.Console;
import cn.featherfly.common.tuple.Tuple;
import cn.featherfly.hammer.config.dsl.ConditionConfig;
import cn.featherfly.hammer.expression.condition.GroupEndExpression;
import cn.featherfly.hammer.expression.condition.GroupExpression;
import cn.featherfly.hammer.sqldb.Constants;

/**
 * abstract muliti repository sql conditions group expression base4.
 *
 * @author zhongj
 * @param <C> condition expression
 * @param <L> logic expression
 * @param <T> filterable repository index tuple type
 * @param <C2> condition config
 * @param <S> repository sql relation
 * @param <B> sql builder
 */
public abstract class AbstractMulitiRepositorySqlConditionsGroupExpressionBase4<C extends GroupExpression<C, L>,
    L extends GroupEndExpression<C, L>, T extends Tuple, C2 extends ConditionConfig<C2>,
    S extends RepositorySqlRelation<S, B>, B extends SqlBuilder>
    extends AbstractMulitiRepositorySqlConditionsGroupExpressionBase3<C, L, T, C2, S, B>
//    implements RepositoryBetweenExpressionBase4<C, L>, RepositoryNotBetweenExpressionBase4<C, L> //
//    , RepositoryContainsExpressionBase4<C, L>, RepositoryNotContainsExpressionBase4<C, L> //
//    , RepositoryEndWithExpressionBase4<C, L>, RepositoryNotEndWithExpressionBase4<C, L>//
//    , RepositoryEqualsExpressionBase4<C, L>, RepositoryNotEqualsExpressionBase4<C, L> //
//    , RepositoryGreatEqualsExpressionBase4<C, L>, RepositoryGreatThanExpressionBase4<C, L> //
//    , RepositoryInExpressionBase4<C, L>, RepositoryNotInExpressionBase4<C, L> //
//    , RepositoryIsNotNullExpressionBase4<C, L>, RepositoryIsNullExpressionBase4<C, L> //
//    , RepositoryLessEqualsExpressionBase4<C, L>, RepositoryLessThanExpressionBase4<C, L> //
//    , RepositoryStartWithExpressionBase4<C, L>, RepositoryNotStartWithExpressionBase4<C, L> //
//    , RepositoryLikeExpressionBase4<C, L>, RepositoryNotLikeExpressionBase4<C, L> //
// 这里注释掉是为了编译速度
/* , RepositoryFieldExpression<C, L> */ {

    /** The repository alias 4. */
    protected final String repositoryAlias4;

    /**
     * Instantiates a new abstract muliti repository sql conditions group
     * expression base 4.
     *
     * @param parent the parent
     * @param index the index
     * @param repositoryRelation the repository relation
     */
    protected AbstractMulitiRepositorySqlConditionsGroupExpressionBase4(L parent, int index, S repositoryRelation) {
        super(parent, index, repositoryRelation);
        repositoryAlias4 = repositoryRelation.getRepositoryRelation(3).getRepositoryAlias();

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
