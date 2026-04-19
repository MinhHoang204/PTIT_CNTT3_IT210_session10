package controller;

import entity.BorrowRequestDTO;

@Controller
public class BorrowController {
    @GetMapping("/borrow/{id}")
    public String showForm(@PathVariable Long id, Model model) {
        model.addAttribute("borrowForm", new BorrowRequestDTO());
        model.addAttribute("equipment", equipmentService.findById(id));
        return "borrow-form";
    }

    @PostMapping("/borrow")
    public String submitForm(
            @Valid @ModelAttribute("borrowForm") BorrowRequestDTO dto,
            BindingResult result,
            RedirectAttributes redirectAttributes,
            Model model
    ) {

        if (result.hasErrors()) {
            model.addAttribute("equipment",
                    equipmentService.findById(dto.getEquipmentId()));
            return "borrow-form";
        }

        borrowService.save(dto);

        redirectAttributes.addFlashAttribute("success",
                "Đăng ký thành công!");

        return "redirect:/";
    }
}