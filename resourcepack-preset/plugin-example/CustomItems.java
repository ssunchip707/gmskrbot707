package com.example.resourcepackdemo;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import net.kyori.adventure.text.Component;

/**
 * resourcepack-preset 와 짝을 이루는 예제 아이템 팩토리.
 * 각 아이템의 커스텀 모델 데이터 값은 pack.mcmeta 옆의 모델 json( overrides )과 반드시 일치해야 한다.
 */
public final class CustomItems {

    private CustomItems() {}

    // --- Paper 1.20.x ~ 1.21.3 : setCustomModelData (레거시, 여전히 널리 지원됨) ---
    public static ItemStack rubySword() {
        ItemStack item = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text("루비 소검"));
        meta.setCustomModelData(100001); // resourcepack-preset/.../models/item/diamond_sword.json 의 predicate 값과 동일
        item.setItemMeta(meta);
        return item;
    }

    public static ItemStack elixirPotion() {
        ItemStack item = new ItemStack(Material.STICK);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text("엘릭서"));
        meta.setCustomModelData(100002); // stick.json 의 predicate 값과 동일
        item.setItemMeta(meta);
        return item;
    }

    public static ItemStack ancientRune() {
        ItemStack item = new ItemStack(Material.PAPER);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(Component.text("고대의 룬"));
        meta.setCustomModelData(100003); // paper.json 의 predicate 값과 동일
        item.setItemMeta(meta);
        return item;
    }

    // --- Paper 1.21.4+ : ItemStack Data Component API (신형, 권장) ---
    // item.setData(DataComponentTypes.ITEM_MODEL, ItemModel.itemModel(Key.key("minecraft:item/custom/ruby_sword")));
    // 이 방식은 overrides 예측(predicate) 없이 모델을 바로 지정하므로
    // assets/minecraft/models/item/custom/ruby_sword.json 만 있으면 되고
    // diamond_sword.json 의 overrides 블록은 생략 가능하다.
}
