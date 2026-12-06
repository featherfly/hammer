
package cn.featherfly.hammer.sqldb.dsl.repository;

import cn.featherfly.common.db.builder.SqlBuilder;
import cn.featherfly.common.lang.Console;
import cn.featherfly.common.tuple.Tuple;
import cn.featherfly.hammer.config.dsl.ConditionConfig;
import cn.featherfly.hammer.expression.condition.GroupEndExpression;
import cn.featherfly.hammer.expression.condition.GroupExpression;
import cn.featherfly.hammer.sqldb.Constants;

/**
 * abstract muliti repository sql conditions group expression base6.
 *
 * @author zhongj
 * @param <C> condition expression
 * @param <L> logic expression
 * @param <T> filterable repository index tuple type
 * @param <C2> condition config
 * @param <S> repository sql relation
 * @param <B> sql builder
 */
public abstract class AbstractMulitiRepositorySqlConditionsGroupExpressionBase6<C extends GroupExpression<C, L>,
    L extends GroupEndExpression<C, L>, T extends Tuple, C2 extends ConditionConfig<C2>,
    S extends RepositorySqlRelation<S, B>, B extends SqlBuilder>
    extends AbstractMulitiRepositorySqlConditionsGroupExpressionBase5<C, L, T, C2, S, B>
//    implements RepositoryBetweenExpressionBase6<C, L>, RepositoryNotBetweenExpressionBase6<C, L> //
//    , RepositoryContainsExpressionBase6<C, L>, RepositoryNotContainsExpressionBase6<C, L> //
//    , RepositoryEndWithExpressionBase6<C, L>, RepositoryNotEndWithExpressionBase6<C, L>//
//    , RepositoryEqualsExpressionBase6<C, L>, RepositoryNotEqualsExpressionBase6<C, L> //
//    , RepositoryGreatEqualsExpressionBase6<C, L>, RepositoryGreatThanExpressionBase6<C, L> //
//    , RepositoryInExpressionBase6<C, L>, RepositoryNotInExpressionBase6<C, L> //
//    , RepositoryIsNotNullExpressionBase6<C, L>, RepositoryIsNullExpressionBase6<C, L> //
//    , RepositoryLessEqualsExpressionBase6<C, L>, RepositoryLessThanExpressionBase6<C, L> //
//    , RepositoryStartWithExpressionBase6<C, L>, RepositoryNotStartWithExpressionBase6<C, L> //
//    , RepositoryLikeExpressionBase6<C, L>, RepositoryNotLikeExpressionBase6<C, L> //
// 这里注释掉是为了编译速度
/* , RepositoryFieldExpression<C, L> */ {

    /** The repository alias 6. */
    protected final String repositoryAlias6;

    /**
     * Instantiates a new abstract muliti repository sql conditions group
     * expression base 6.
     *
     * @param parent the parent
     * @param index the index
     * @param repositoryRelation the repository relation
     */
    protected AbstractMulitiRepositorySqlConditionsGroupExpressionBase6(L parent, int index, S repositoryRelation) {
        super(parent, index, repositoryRelation);
        repositoryAlias6 = repositoryRelation.getRepositoryRelation(5).getRepositoryAlias();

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
