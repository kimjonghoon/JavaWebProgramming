function selectRange(obj) {
    if (window.getSelection) {
        const selected = window.getSelection();
        selected.selectAllChildren(obj);
    } else if (document.body.createTextRange) {
        const range = document.body.createTextRange();
        range.moveToElementText(obj);
        range.select();
    }
}
function formatTargetDate(selector, locale, style) {
	$(selector).text(function() {
		const rawDate = $(this).text().trim();
		if (!rawDate) return;
		const dateObj = new Date(rawDate);
		const formattedDate = new Intl.DateTimeFormat(locale, {dateStyle:style}).format(dateObj);
		return formattedDate;
	});
}
