package net.java_school.commons.paging;

import java.util.Map;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("mysql")
public class MySqlPagingParameterBuilder implements PagingParameterBuilder {

	@Override
	public void applyPaging(Map<String, Object> map, int page, int recordsPerPage) {
		Integer offset = (page - 1) * recordsPerPage;
		Integer rowCount = recordsPerPage;
		map.put("offset", offset);
		map.put("rowCount", rowCount);
	}
}