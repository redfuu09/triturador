package com.redfu.triturador.client;

import com.redfu.triturador.CrusherMenu;
import com.redfu.triturador.TrituradorMod;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;

import java.lang.reflect.Method;

public class TrituradorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        registerScreen();
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private void registerScreen() {
        try {
            Class<?> constructorClass = null;
            for (Class<?> inner : MenuScreens.class.getDeclaredClasses()) {
                if (inner.getSimpleName().equals("ScreenConstructor")) constructorClass = inner;
            }
            Object constructor = java.lang.reflect.Proxy.newProxyInstance(
                    getClass().getClassLoader(), new Class<?>[]{constructorClass},
                    (proxy, method, args) -> new CrusherScreen(
                            (CrusherMenu) args[0],
                            (net.minecraft.world.entity.player.Inventory) args[1],
                            (net.minecraft.network.chat.Component) args[2]));
            Method register = MenuScreens.class.getDeclaredMethod("register",
                    net.minecraft.world.inventory.MenuType.class, constructorClass);
            register.setAccessible(true);
            register.invoke(null, TrituradorMod.CRUSHER_MENU, constructor);
        } catch (Exception e) {
            throw new RuntimeException("Falha ao registrar tela do Triturador", e);
        }
    }
}
