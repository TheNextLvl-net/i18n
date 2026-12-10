import org.jspecify.annotations.NullMarked;

@NullMarked
module net.thenextlvl.i18n {
    requires net.kyori.adventure.key;
    requires net.kyori.adventure.text.minimessage;

    requires static org.jetbrains.annotations;
    requires static org.jspecify;
    requires net.kyori.adventure.text.logger.slf4j;

    exports net.thenextlvl.i18n;
}
