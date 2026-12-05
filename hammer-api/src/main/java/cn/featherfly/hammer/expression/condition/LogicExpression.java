
package cn.featherfly.hammer.expression.condition;

import cn.featherfly.common.lang.AssertIllegalArgument;
import cn.featherfly.common.operator.LogicOperator;

/**
 * logic expression. 逻辑条件.
 *
 * @author zhongj
 * @param <C> the generic type
 * @param <L> the generic type
 */
public interface LogicExpression<C extends ConditionExpression, L extends LogicExpression<C, L>> extends Expression {

    /**
     * 根据传入参数进行逻辑运算.
     *
     * @param operator the operator
     * @return ConditionExpression
     */
    default C logic(LogicOperator operator) {
        AssertIllegalArgument.isNotNull(operator, "operator");
        switch (operator) {
            case AND:
                return and();
            case OR:
                return or();
            default:
                throw new UnsupportedOperationException();
        }
    }

    /**
     * 根据传入参数进行逻辑运算.
     *
     * @param operator the operator
     * @param logicExpression the logic expression
     * @return LogicExpression
     */
    default L logic(LogicOperator operator, LogicExpression<?, ?> logicExpression) {
        AssertIllegalArgument.isNotNull(operator, "operator");
        switch (operator) {
            case AND:
                return and(logicExpression);
            case OR:
                return or(logicExpression);
            default:
                throw new UnsupportedOperationException();
        }
    }

    /**
     * 根据传入参数进行逻辑运算.
     *
     * @param <G> the generic type
     * @param <GC> the generic type
     * @param <GL> the generic type
     * @param operator the operator
     * @param conditionExpression the condition expression
     * @return LogicExpression
     */
    default <G extends GroupExpression<GC, GL>, GC extends ConditionExpression,
        GL extends GroupEndExpression<GC, GL>> G logic(LogicOperator operator, G conditionExpression) {
        AssertIllegalArgument.isNotNull(operator, "operator");
        switch (operator) {
            case AND:
                return and(conditionExpression);
            case OR:
                return or(conditionExpression);
            default:
                throw new UnsupportedOperationException();
        }
    }

    // ----------------------------------------------------------------------------------------------------------------

    /**
     * logic and. 逻辑与.
     *
     * @return ConditionExpression
     */
    C and();

    /**
     * logic and. 逻辑与.
     *
     * @param logicExpression the logic expression
     * @return LogicExpression
     */
    L and(LogicExpression<?, ?> logicExpression);

    /**
     * logic and. 逻辑与.
     *
     * @param <G> the GroupExpression type
     * @param <C0> the generic type
     * @param <L0> the generic type
     * @param conditionExpression the condition expression
     * @return ConditionExpression
     */
    default <G extends GroupExpression<C0, L0>, C0 extends ConditionExpression,
        L0 extends GroupEndExpression<C0, L0>> G and(G conditionExpression) {
        and();
        return conditionExpression;
    }

    /**
     * logic or. 逻辑或.
     *
     * @return ConditionExpression
     */
    C or();

    /**
     * logic or. 逻辑与.
     *
     * @param logicExpression the logic expression
     * @return LogicExpression
     */
    L or(LogicExpression<?, ?> logicExpression);

    /**
     * logic or. 逻辑或.
     *
     * @param <G> the GroupExpression type
     * @param <C0> the condition expression type
     * @param <L0> the logic expression type
     * @param conditionExpression the condition expression
     * @return ConditionExpression
     */
    default <G extends GroupExpression<C0, L0>, C0 extends ConditionExpression,
        L0 extends GroupEndExpression<C0, L0>> G or(G conditionExpression) {
        or();
        return conditionExpression;
    }

    // /**
    // * 结束当前条件逻辑组并返回上一级逻辑组 {@link ConditionExpression#group()}
    // *
    // * @return parent LogicBuilder
    // */
    // L parent();
}
