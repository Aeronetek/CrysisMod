package com.blaster.crysismod.item.interfaces;

import java.util.function.Consumer;

public interface IRenderable {

   void initializeRenderer(Consumer<ICustomRenderer> consumer);
}
