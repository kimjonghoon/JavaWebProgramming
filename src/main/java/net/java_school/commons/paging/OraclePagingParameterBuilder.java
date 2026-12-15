package net.java_school.commons.paging;

import java.util.Map;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("oracle")
public class OraclePagingParameterBuilder implements PagingParameterBuilder {

	@Override
	public void applyPaging(Map<String, Object> map, int page, int recordsPerPage) {
		Integer startRecord = (page -1) * recordsPerPage + 1;
		Integer endRecord = page * recordsPerPage;
		map.put("start", startRecord);
		map.put("end", endRecord);
	}
}