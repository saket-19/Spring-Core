package com.rays.ctl;

import java.text.SimpleDateFormat;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.rays.dto.UserDTO;
import com.rays.form.UserForm;
import com.rays.service.UserService;

@Controller
@RequestMapping("/ctl/User")
public class UserCtl {

	@Autowired
	UserService service;

	@ModelAttribute("form")
	public void preload(Model model) {
		List list = service.search(null, 0, 0);
		model.addAttribute("userList", list);
	}

	@GetMapping
	public String display(@RequestParam(required = false) Long id,
	        @ModelAttribute("form") UserForm form,
	        Model model) {
	    if (id != null && id > 0) {

	        UserDTO dto = service.findByPk(id);

	        form.setId(dto.getId());
	        form.setFirstName(dto.getFirstName());
	        form.setLastName(dto.getLastName());
	        form.setLogin(dto.getLogin());
	        form.setPassword(dto.getPassword());
	        form.setDob(dto.getDob().toString()); // format if needed
	        form.setAddress(dto.getAddress());

			
	    }

	    return "UserView";
	}
	@PostMapping
	public String save(@ModelAttribute("form") @Valid UserForm form,
			BindingResult bindingResult, Model model) throws Exception {

		if (bindingResult.hasErrors()) {
			return "UserView";
		}

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		UserDTO dto = new UserDTO();

		dto.setId(form.getId());
		dto.setFirstName(form.getFirstName());
		dto.setLastName(form.getLastName());
		dto.setLogin(form.getLogin());
		dto.setPassword(form.getPassword());
		dto.setDob(sdf.parse(form.getDob()));
		dto.setAddress(form.getAddress());

		if (form.getId() > 0) {

			service.update(dto);
			model.addAttribute("success", "User Updated Successfully..!!");

		} else {

			service.add(dto);
			model.addAttribute("success", "User Added Successfully..!!");
		}

		return "UserView";
	}

	@GetMapping("/search")
	public String search(@ModelAttribute("form") UserForm form, Model model) {

		List<UserDTO> list = service.search(null, 1, 5);

		model.addAttribute("list", list);

		return "UserListView";

	}

	@PostMapping("search")
	public String search(@ModelAttribute("form") UserForm form, @RequestParam(required = false) String operation,
			Model model) {

		UserDTO dto = null;

		int pageNo = 1;
		int pageSize = 5;

		if (operation.equals("next")) {
			pageNo++;
		}

		if (operation.equals("previous")) {
			pageNo--;
		}

		if (operation.equals("delete")) {
			if (form.getIds() != null && form.getIds().length > 0) {
				for (long id : form.getIds()) {
					service.delete(id);
					model.addAttribute("msg", "records deleted successfully");
				}
			} else {
				model.addAttribute("msg", "select at least one or more records");
			}
		}

		form.setPageNo(pageNo);
		List list = service.search(dto, pageNo, pageSize);

		model.addAttribute("list", list);

		return "UserListView";
	}

}