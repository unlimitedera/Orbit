'use strict';
'require view';

/* Orbit: shows the Orbit dashboard inside the router page (Services, Orbit). */
return view.extend({
	handleSaveApply: null,
	handleSave: null,
	handleReset: null,

	render: function() {
		var url = '/orbit/';
		return E('div', { 'class': 'cbi-map' }, [
			E('h2', {}, 'Orbit'),
			E('div', { 'class': 'cbi-map-descr' }, 'Your Orbit dashboard. It also opens on its own at orbit.home.'),
			E('p', {}, E('a', { 'class': 'btn cbi-button cbi-button-action', 'href': url, 'target': '_blank', 'rel': 'noopener' }, 'Open Orbit in its own page')),
			E('iframe', {
				'src': url,
				'title': 'Orbit',
				'style': 'width:100%;height:78vh;min-height:520px;border:0;border-radius:10px;margin-top:.5em;background:transparent'
			})
		]);
	}
});
