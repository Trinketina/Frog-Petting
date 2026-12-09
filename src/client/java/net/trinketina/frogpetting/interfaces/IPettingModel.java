package net.trinketina.frogpetting.interfaces;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

import java.util.Optional;

public interface IPettingModel<S> {
    void frog_Petting$setPettingAnim(Entity entity, float entity_bob, boolean isLayer);

    //void prepareAnim(LivingEntity entity, float entity_bob);

    default boolean frog_petting$runsInPrepare() { return false;}

    ModelPart frog_petting$getModelRoot();

    void frog_petting$setModelRoot(ModelPart root);

    Optional<ModelPart> frog_petting$getAnyDescendantWithName(String string);

    void frog_petting$resetPose();

}