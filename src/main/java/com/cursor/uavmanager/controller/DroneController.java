package com.cursor.uavmanager.controller;

import com.cursor.uavmanager.domain.Drone;
import com.cursor.uavmanager.service.DroneService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;
import java.util.List;

/**
 * 无人机管理控制器。
 * <p>
 * 类上的 RequestMapping 注解表示本类所有接口 URL 前缀都是 /drones。
 * 返回字符串为 Thymeleaf 模板名或 redirect 重定向地址。
 * </p>
 */
@Controller
@RequestMapping("/drones")
public class DroneController {

    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    /**
     * 列表页与搜索。
     * GET /drones 或 GET /drones?q=关键字
     */
    @GetMapping
    public String list(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Drone> drones = droneService.list(q);
        model.addAttribute("drones", drones);
        model.addAttribute("q", q);
        model.addAttribute("drone", new Drone());
        return "drone_list";
    }

    /**
     * 打开新增表单页（尚未写入数据库）。
     * GET /drones/new
     */
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("drone", new Drone());
        model.addAttribute("mode", "create");
        return "drone_form";
    }

    /**
     * 提交新增。
     * POST /drones，表单通过 ModelAttribute 绑定为 Drone 对象。
     */
    @PostMapping
    public String create(@Valid @ModelAttribute("drone") Drone drone,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("mode", "create");
            return "drone_form";
        }
        droneService.create(drone);
        redirectAttributes.addFlashAttribute("msg", "新增成功");
        return "redirect:/drones";
    }

    /**
     * 打开编辑表单页。
     * GET 路径示例：/drones/5/edit
     */
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Model model) {
        Drone drone = droneService.getById(id);
        if (drone == null) {
            return "redirect:/drones";
        }
        model.addAttribute("drone", drone);
        model.addAttribute("mode", "edit");
        return "drone_form";
    }

    /**
     * 提交修改。
     * POST 路径示例：/drones/5
     */
    @PostMapping("/{id}")
    public String update(@PathVariable("id") Long id,
                         @Valid @ModelAttribute("drone") Drone drone,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("mode", "edit");
            return "drone_form";
        }
        drone.setId(id);
        Drone updated = droneService.update(drone);
        if (updated == null) {
            redirectAttributes.addFlashAttribute("msg", "记录不存在");
        } else {
            redirectAttributes.addFlashAttribute("msg", "修改成功");
        }
        return "redirect:/drones";
    }

    /**
     * 删除一条记录。
     * POST 路径示例：/drones/5/delete
     */
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirectAttributes) {
        droneService.deleteById(id);
        redirectAttributes.addFlashAttribute("msg", "删除成功");
        return "redirect:/drones";
    }
}
