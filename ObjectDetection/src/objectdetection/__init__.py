from typing import Iterator

from networktables import NetworkTablesInstance
from torch import Tensor
from ultralytics import YOLO
from ultralytics.engine.results import Results
from PIL import Image, ImageDraw
import numpy

from concurrent.futures import ProcessPoolExecutor, ThreadPoolExecutor

import cv2


def main() -> None:

    running = True

    nt = NetworkTablesInstance.getDefault()
    nt.setServerTeam(7553)
    nt.startClient("ObjClient")

    data_table = nt.getTable("CameraDataTable")

    caps: list[cv2.VideoCapture] = [cv2.VideoCapture(0)]
    model = YOLO("yolov8n.pt")

    while running:

        for c in caps:
            update(model, c)

        cv2.waitKey(60)

    for c in caps:
        c.release()


def read_cap(capture: cv2.VideoCapture) -> Image.Image:

    ret, frame = capture.read()

    cvt = cv2.cvtColor(frame, cv2.COLOR_RGB2RGBA)

    return Image.fromarray(cvt)


def draw(img: Image.Image, res: Iterator[Results | Tensor]):
    draw_img = ImageDraw.Draw(img)

    for r in res:

        boxes = r.boxes.xyxy.cpu().numpy()

        for x1, y1, x2, y2 in boxes:
            draw_img.rectangle([x1, y1, x2, y2], outline=(255, 0, 0), width=3)


def update(model: YOLO, cap: cv2.VideoCapture):
    img = read_cap(cap)
    res = iter(model.predict(img))
    draw(img, res)

    cv_img = numpy.array(img)
    cv2.imshow(f"{cap.getBackendName()}", cv_img)
