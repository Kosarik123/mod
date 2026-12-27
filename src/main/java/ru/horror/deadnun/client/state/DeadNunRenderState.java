package ru.horror.deadnun.client.state;

/** Данные анимации, собранные из сущности за текущий кадр. */
public final class DeadNunRenderState {
   public float ageInTicks;
   public float walkAnimationPos;
   public float walkAnimationSpeed;
   public float bodyRot;
   public float xRot;
   public float yRot;
   public float deathTime;
   public int mood;
   public float stand;
   public float grab;
   public float knock;
   public float scare;
   public int kind;
   public float preyX;
   public float preyY = 10.0F;
   public float preyZ = -40.0F;
}
