output "public_ip" {
  value = google_compute_address.main.address
}

output "instance_name" {
  value = google_compute_instance.main.name
}