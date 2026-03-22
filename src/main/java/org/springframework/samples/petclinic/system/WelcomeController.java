/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.samples.petclinic.system;

import java.util.List;

import org.springframework.samples.petclinic.owner.Owner;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.persistence.EntityManager;

@Controller
class WelcomeController {

	private final ObjectProvider<EntityManager> entityManagerProvider;

	WelcomeController(ObjectProvider<EntityManager> entityManagerProvider) {
		this.entityManagerProvider = entityManagerProvider;
	}

	@GetMapping("/")
	public String welcome(Model model) {
		model.addAttribute("totalClients", count("select count(o) from Owner o"));
		model.addAttribute("totalVehicles", count("select count(p) from Pet p"));
		model.addAttribute("totalServiceJobs", count("select count(v) from Visit v"));
		model.addAttribute("totalCities", count("select count(distinct o.city) from Owner o"));
		model.addAttribute("technicianCount", count("select count(v) from Vet v"));
		model.addAttribute("recentOwners", recentOwners());
		return "welcome";
	}

	private long count(String jpql) {
		EntityManager entityManager = this.entityManagerProvider.getIfAvailable();
		if (entityManager == null) {
			return 0;
		}
		return entityManager.createQuery(jpql, Long.class).getSingleResult();
	}

	private List<Owner> recentOwners() {
		EntityManager entityManager = this.entityManagerProvider.getIfAvailable();
		if (entityManager == null) {
			return List.of();
		}
		return entityManager.createQuery("select o from Owner o order by o.id desc", Owner.class)
			.setMaxResults(4)
			.getResultList();
	}

}
