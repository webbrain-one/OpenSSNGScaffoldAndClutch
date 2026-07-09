import dev.southside.Southside;
import dev.southside.module.impl.movement.StrafeFix;
import dev.southside.utils.misc.Pair;
import dev.southside.utils.rotation.MoveFixMode;
import dev.southside.utils.rotation.Priority;
import dev.southside.utils.types.Rotation;
import dev.undefinedteam.obfuscator.annotations.inline.BytecodeInline;

/*
    这套架构是 先在一个event里面让所有需要转头的模块计算好转头，并存入一个集合里面，携带的信息有movefix，rot和优先级
    然后再通过优先级选取转头
    在此方法执行完毕后，call一个event，在此event内，所有模块计算raytrace，可以完美避免rise那套架构存在的多模块raytrace打架问题
     */
@BytecodeInline
public static void choose() {
    if (mc.player != null) {
        rotationEvent.setDisableRotation(false);
        Southside.INSTANCE.getEventBus().call(rotationEvent); //caller
//            if (mc.currentScreen != null) {
//                return;
//            }
        if (rotationList.isEmpty()) {
            setRotation(null);
        }
        RotationUtils.rotation = rotationEvent.isDisableRotation() ? null : getRandomRotation(rotationList);
        rotationList.clear();
    }
}
        @BytecodeInline
        public static boolean accepted(int priority) {
            int highestPriorityValue = rotationList.stream()
                    .mapToInt(Pair::getValue)
                    .max()
                    .orElse(Integer.MIN_VALUE);

            return priority >= highestPriorityValue;
        }

        public static void setRotationDirectly(Rotation rotation, MoveFixMode fixMode) {
            RotationUtils.rotation = rotation;
            RotationUtils.strafeFixMode = fixMode;
        }
        @BytecodeInline
        public static void setRotation(Rotation rotation, int priority) {
            rotationList.add(new Pair<>(rotation, priority));
        }
        @BytecodeInline
        public static void setRotation(Rotation rotation, int priority, MoveFixMode mode) {
            setRotation(rotation, priority);
            strafeFixMode = mode;
        }
        @BytecodeInline
        public static void setRotation(Rotation angles) {
            setRotation(angles, Priority.Lower);
            strafeFixMode = Southside.INSTANCE.getModuleManager().get(StrafeFix.class).getMode();
        }