$(document).ready(function () {
    $("#languageDropdownMenuButton a").click(function (e) {
        e.preventDefault(); // cancel the link behaviour
        let languageSelectedText = $(this).text();
        let languageSelectedValue = $(this).attr("value") || $(this).data("lang") || '';
        languageSelectedValue = languageSelectedValue.toLowerCase();
        if (languageSelectedText && $("#btnLanguage").length) {
            $("#btnLanguage").text(languageSelectedText);
        }
        if (languageSelectedValue) {
            // use href assignment (works better with browser history than replace in some cases)
            window.location.href = '?lang=' + languageSelectedValue;
        }
        return false;
    });
});