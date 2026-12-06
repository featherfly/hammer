
package cn.featherfly.hammer.sqldb.dsl.repository;

import cn.featherfly.common.db.builder.SqlBuilder;
import cn.featherfly.common.lang.Console;
import cn.featherfly.common.tuple.Tuple;
import cn.featherfly.hammer.config.dsl.ConditionConfig;
import cn.featherfly.hammer.expression.condition.GroupEndExpression;
import cn.featherfly.hammer.expression.condition.GroupExpression;
import cn.featherfly.hammer.sqldb.Constants;

/**
 * abstract muliti repository sql conditions group expression base3.
 *
 * @author zhongj
 * @param <C> condition expression
 * @param <L> logic expression
 * @param <T> filterable repository index tuple type
 * @param <C2> condition config
 * @param <S> repository sql relation
 * @param <B> sql builder
 */
public abstract class AbstractMulitiRepositorySqlConditionsGroupExpressionBase3<C extends GroupExpression<C, L>,
    L extends GroupEndExpression<C, L>, T extends Tuple, C2 extends ConditionConfig<C2>,
    S extends RepositorySqlRelation<S, B>, B extends SqlBuilder>
    extends AbstractMulitiRepositorySqlConditionsGroupExpressionBase2<C, L, T, C2, S, B>
//    implements RepositoryBetweenExpressionBase3<C, L>, RepositoryNotBetweenExpressionBase3<C, L> //
//    , RepositoryContainsExpressionBase3<C, L>, RepositoryNotContainsExpressionBase3<C, L> //
//    , RepositoryEndWithExpressionBase3<C, L>, RepositoryNotEndWithExpressionBase3<C, L>//
//    , RepositoryEqualsExpressionBase3<C, L>, RepositoryNotEqualsExpressionBase3<C, L> //
//    , RepositoryGreatEqualsExpressionBase3<C, L>, RepositoryGreatThanExpressionBase3<C, L> //
//    , RepositoryInExpressionBase3<C, L>, RepositoryNotInExpressionBase3<C, L> //
//    , RepositoryIsNotNullExpressionBase3<C, L>, RepositoryIsNullExpressionBase3<C, L> //
//    , RepositoryLessEqualsExpressionBase3<C, L>, RepositoryLessThanExpressionBase3<C, L> //
//    , RepositoryStartWithExpressionBase3<C, L>, RepositoryNotStartWithExpressionBase3<C, L> //
//    , RepositoryLikeExpressionBase3<C, L>, RepositoryNotLikeExpressionBase3<C, L> //
// 这里注释掉是为了编译速度
/* , RepositoryFieldExpression<C, L> */ {

    /** The repository alias 3. */
    protected final String repositoryAlias3;

    /**
     * Instantiates a new abstract muliti repository sql conditions group
     * expression base 3.
     *
     * @param parent the parent
     * @param index the index
     * @param repositoryRelation the repository relation
     */
    protected AbstractMulitiRepositorySqlConditionsGroupExpressionBase3(L parent, int index, S repositoryRelation) {
        super(parent, index, repositoryRelation);
        repositoryAlias3 = repositoryRelation.getRepositoryRelation(2).getRepositoryAlias();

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
